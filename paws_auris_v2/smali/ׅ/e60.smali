.class public final Lׅ/e60;
.super Lׅ/mr;
.source "_"

# interfaces
.implements Lׅ/x72;
.implements Lׅ/zj0;
.implements Lׅ/gl1;
.implements Lׅ/v60;


# instance fields
.field public final b:Lׅ/f60;

.field public final d:Lׅ/f60;

.field public final e:Landroid/os/Handler;

.field public final f:Lׅ/s60;

.field public final synthetic g:Lׅ/f60;


# direct methods
.method public constructor <init>(Lׅ/f60;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/e60;->g:Lׅ/f60;

    .line 5
    .line 6
    new-instance v0, Landroid/os/Handler;

    .line 7
    .line 8
    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lׅ/e60;->b:Lׅ/f60;

    .line 12
    .line 13
    iput-object p1, p0, Lׅ/e60;->d:Lׅ/f60;

    .line 14
    .line 15
    iput-object v0, p0, Lׅ/e60;->e:Landroid/os/Handler;

    .line 16
    .line 17
    new-instance p1, Lׅ/s60;

    .line 18
    .line 19
    invoke-direct {p1}, Landroidx/fragment/app/A;-><init>()V

    .line 20
    .line 21
    .line 22
    iput-object p1, p0, Lׅ/e60;->f:Lׅ/s60;

    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public final getLifecycle()Lׅ/tj0;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/e60;->g:Lׅ/f60;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/f60;->e:Lׅ/bk0;

    .line 4
    .line 5
    return-object v0
.end method

.method public final getSavedStateRegistry()Lׅ/dl1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/e60;->g:Lׅ/f60;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/jn;->getSavedStateRegistry()Lׅ/dl1;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final getViewModelStore()Lׅ/w72;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/e60;->g:Lׅ/f60;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/jn;->getViewModelStore()Lׅ/w72;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final t(I)Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/e60;->g:Lׅ/f60;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final u()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/e60;->g:Lׅ/f60;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/view/Window;->peekDecorView()Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    return v0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    return v0
.end method

.method public final В(Landroidx/fragment/app/B;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/e60;->g:Lׅ/f60;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/f60;->onAttachFragment(Landroidx/fragment/app/B;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
