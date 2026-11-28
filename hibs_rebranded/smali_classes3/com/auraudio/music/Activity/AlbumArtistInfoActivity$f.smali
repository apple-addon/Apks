.class public Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter$OnIntro;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->V3(Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter$OnAvatar;

.field public final synthetic b:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter$OnAvatar;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$f;->b:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$f;->a:Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter$OnAvatar;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$f;Ljava/lang/Throwable;Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter$OnAvatar;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$f;->e(Ljava/lang/Throwable;Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter$OnAvatar;)V

    return-void
.end method

.method public static synthetic b(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$f;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$f;->f(Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic c(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$f;Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter$OnAvatar;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$f;->d(Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter$OnAvatar;Landroid/view/View;)V

    return-void
.end method


# virtual methods
.method public final synthetic d(Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter$OnAvatar;Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p2, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$f;->b:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;

    .line 2
    .line 3
    invoke-static {p2}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->K3(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;)Landroid/widget/TextView;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    const v0, 0x7f130364

    .line 8
    .line 9
    .line 10
    invoke-virtual {p2, v0}, Landroid/widget/TextView;->setText(I)V

    .line 11
    .line 12
    .line 13
    iget-object p2, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$f;->b:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;

    .line 14
    .line 15
    invoke-static {p2}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->L3(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;)Landroid/widget/EditText;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    invoke-virtual {p2}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$f;->b:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;

    .line 28
    .line 29
    invoke-static {v0}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->T3(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;)Lt5/j;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    check-cast v0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;

    .line 34
    .line 35
    invoke-virtual {v0, p2, p0}, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->loadIntro(Ljava/lang/String;Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter$OnIntro;)V

    .line 36
    .line 37
    .line 38
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$f;->b:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;

    .line 39
    .line 40
    invoke-static {v0}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->S3(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    if-nez v0, :cond_0

    .line 49
    .line 50
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$f;->b:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;

    .line 51
    .line 52
    invoke-static {v0}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->T3(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;)Lt5/j;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    check-cast v0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;

    .line 57
    .line 58
    invoke-virtual {v0, p2, p1}, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->loadAvatar(Ljava/lang/String;Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter$OnAvatar;)V

    .line 59
    .line 60
    .line 61
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$f;->b:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;

    .line 62
    .line 63
    invoke-static {p1}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->K3(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;)Landroid/widget/TextView;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    const/4 p2, 0x0

    .line 68
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 69
    .line 70
    .line 71
    return-void
.end method

.method public final synthetic e(Ljava/lang/Throwable;Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter$OnAvatar;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$f;->b:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->J3(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;)Landroid/widget/TextView;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    xor-int/lit8 v0, v0, 0x1

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-static {v0, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$f;->b:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;

    .line 32
    .line 33
    invoke-static {p1}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->K3(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;)Landroid/widget/TextView;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    const/4 v0, 0x0

    .line 38
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 39
    .line 40
    .line 41
    iget-object p1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$f;->b:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;

    .line 42
    .line 43
    invoke-static {p1}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->K3(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;)Landroid/widget/TextView;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$f;->b:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;

    .line 48
    .line 49
    const v1, 0x7f13059b

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 57
    .line 58
    .line 59
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$f;->b:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;

    .line 60
    .line 61
    invoke-static {p1}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->K3(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;)Landroid/widget/TextView;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    new-instance v0, Lcom/auraudio/music/Activity/s;

    .line 66
    .line 67
    invoke-direct {v0, p0, p2}, Lcom/auraudio/music/Activity/s;-><init>(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$f;Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter$OnAvatar;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 71
    .line 72
    .line 73
    return-void
.end method

.method public final synthetic f(Ljava/lang/String;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$f;->b:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->K3(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;)Landroid/widget/TextView;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/16 v1, 0x8

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$f;->b:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;

    .line 13
    .line 14
    invoke-static {v0}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->J3(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;)Landroid/widget/TextView;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    const-string v1, "\n"

    .line 19
    .line 20
    const-string v2, "<br>"

    .line 21
    .line 22
    invoke-virtual {p1, v1, v2}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-static {p1}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public onFailed(Ljava/lang/Throwable;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$f;->b:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$f;->b:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/app/Activity;->isDestroyed()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$f;->b:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;

    .line 18
    .line 19
    invoke-static {v0}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->P3(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;)LP6/A;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-nez v0, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$f;->b:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;

    .line 31
    .line 32
    iget-object v1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$f;->a:Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter$OnAvatar;

    .line 33
    .line 34
    new-instance v2, Lcom/auraudio/music/Activity/q;

    .line 35
    .line 36
    invoke-direct {v2, p0, p1, v1}, Lcom/auraudio/music/Activity/q;-><init>(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$f;Ljava/lang/Throwable;Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter$OnAvatar;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0, v2}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 40
    .line 41
    .line 42
    :cond_1
    :goto_0
    return-void
.end method

.method public onSuccess(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$f;->b:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$f;->b:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/app/Activity;->isDestroyed()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$f;->b:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;

    .line 18
    .line 19
    invoke-static {v0}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->P3(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;)LP6/A;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-nez v0, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$f;->b:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;

    .line 31
    .line 32
    new-instance v1, Lcom/auraudio/music/Activity/r;

    .line 33
    .line 34
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/Activity/r;-><init>(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$f;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 38
    .line 39
    .line 40
    iget-object p1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$f;->b:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;

    .line 41
    .line 42
    invoke-static {p1}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->J3(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;)Landroid/widget/TextView;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    const/4 v0, 0x0

    .line 47
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 48
    .line 49
    .line 50
    :cond_1
    :goto_0
    return-void
.end method
