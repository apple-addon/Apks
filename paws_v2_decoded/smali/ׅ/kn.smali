.class public Lׅ/kn;
.super Landroid/app/Dialog;
.source "_"

# interfaces
.implements Lׅ/zj0;
.implements Lׅ/gl1;


# instance fields
.field public final A:Lׅ/ka1;

.field public B:Lׅ/bk0;

.field public final X:Lׅ/py0;


# direct methods
.method public constructor <init>(Landroid/content/Context;I)V
    .locals 1

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1, p2}, Landroid/app/Dialog;-><init>(Landroid/content/Context;I)V

    .line 7
    .line 8
    .line 9
    new-instance p1, Lׅ/fl1;

    .line 10
    .line 11
    new-instance p2, Lׅ/qe1;

    .line 12
    .line 13
    const/4 v0, 0x7

    .line 14
    invoke-direct {p2, v0, p0}, Lׅ/qe1;-><init>(ILjava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    invoke-direct {p1, p0, p2}, Lׅ/fl1;-><init>(Lׅ/gl1;Lׅ/qe1;)V

    .line 18
    .line 19
    .line 20
    new-instance p2, Lׅ/ka1;

    .line 21
    .line 22
    invoke-direct {p2, p1}, Lׅ/ka1;-><init>(Lׅ/fl1;)V

    .line 23
    .line 24
    .line 25
    iput-object p2, p0, Lׅ/kn;->A:Lׅ/ka1;

    .line 26
    .line 27
    new-instance p1, Lׅ/py0;

    .line 28
    .line 29
    new-instance p2, Lׅ/Н;

    .line 30
    .line 31
    const/16 v0, 0x13

    .line 32
    .line 33
    invoke-direct {p2, v0, p0}, Lׅ/Н;-><init>(ILjava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    invoke-direct {p1, p2}, Lׅ/py0;-><init>(Ljava/lang/Runnable;)V

    .line 37
    .line 38
    .line 39
    iput-object p1, p0, Lׅ/kn;->X:Lׅ/py0;

    .line 40
    .line 41
    return-void
.end method

.method public static В(Lׅ/kn;)V
    .locals 0

    .line 1
    invoke-super {p0}, Landroid/app/Dialog;->onBackPressed()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final B()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "<this>"

    .line 13
    .line 14
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const v2, 0x7f0d07fc

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v2, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    const v2, 0x7f0d07fd

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0, v2, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    const v1, 0x7f0d07fe

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0, v1, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    return-void
.end method

.method public addContentView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V
    .locals 1

    .line 1
    const-string v0, "view"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lׅ/kn;->B()V

    .line 7
    .line 8
    .line 9
    invoke-super {p0, p1, p2}, Landroid/app/Dialog;->addContentView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final getLifecycle()Lׅ/tj0;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/kn;->B:Lׅ/bk0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lׅ/bk0;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lׅ/bk0;-><init>(Lׅ/zj0;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lׅ/kn;->B:Lׅ/bk0;

    .line 11
    .line 12
    :cond_0
    return-object v0
.end method

.method public final getSavedStateRegistry()Lׅ/dl1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/kn;->A:Lׅ/ka1;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/ka1;->X:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, Lׅ/dl1;

    .line 6
    .line 7
    return-object v0
.end method

.method public final onBackPressed()V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/kn;->X:Lׅ/py0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/py0;->В()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, Landroid/app/Dialog;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 5
    .line 6
    const/16 v1, 0x21

    .line 7
    .line 8
    if-lt v0, v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/app/Dialog;->getOnBackInvokedDispatcher()Landroid/window/OnBackInvokedDispatcher;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget-object v1, p0, Lׅ/kn;->X:Lׅ/py0;

    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    const-string v2, "invoker"

    .line 20
    .line 21
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    iput-object v0, v1, Lׅ/py0;->х:Landroid/window/OnBackInvokedDispatcher;

    .line 25
    .line 26
    iget-boolean v0, v1, Lׅ/py0;->X:Z

    .line 27
    .line 28
    invoke-virtual {v1, v0}, Lׅ/py0;->B(Z)V

    .line 29
    .line 30
    .line 31
    :cond_0
    iget-object v0, p0, Lׅ/kn;->A:Lׅ/ka1;

    .line 32
    .line 33
    invoke-virtual {v0, p1}, Lׅ/ka1;->Н(Landroid/os/Bundle;)V

    .line 34
    .line 35
    .line 36
    iget-object p1, p0, Lׅ/kn;->B:Lׅ/bk0;

    .line 37
    .line 38
    if-nez p1, :cond_1

    .line 39
    .line 40
    new-instance p1, Lׅ/bk0;

    .line 41
    .line 42
    invoke-direct {p1, p0}, Lׅ/bk0;-><init>(Lׅ/zj0;)V

    .line 43
    .line 44
    .line 45
    iput-object p1, p0, Lׅ/kn;->B:Lׅ/bk0;

    .line 46
    .line 47
    :cond_1
    sget-object v0, Lׅ/rj0;->ON_CREATE:Lׅ/rj0;

    .line 48
    .line 49
    invoke-virtual {p1, v0}, Lׅ/bk0;->х(Lׅ/rj0;)V

    .line 50
    .line 51
    .line 52
    return-void
.end method

.method public final onSaveInstanceState()Landroid/os/Bundle;
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/app/Dialog;->onSaveInstanceState()Landroid/os/Bundle;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lׅ/kn;->A:Lׅ/ka1;

    .line 6
    .line 7
    invoke-virtual {v1, v0}, Lׅ/ka1;->H(Landroid/os/Bundle;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public onStart()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/app/Dialog;->onStart()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lׅ/kn;->B:Lׅ/bk0;

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    new-instance v0, Lׅ/bk0;

    .line 9
    .line 10
    invoke-direct {v0, p0}, Lׅ/bk0;-><init>(Lׅ/zj0;)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lׅ/kn;->B:Lׅ/bk0;

    .line 14
    .line 15
    :cond_0
    sget-object v1, Lׅ/rj0;->ON_RESUME:Lׅ/rj0;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lׅ/bk0;->х(Lׅ/rj0;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public onStop()V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/kn;->B:Lׅ/bk0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lׅ/bk0;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lׅ/bk0;-><init>(Lׅ/zj0;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lׅ/kn;->B:Lׅ/bk0;

    .line 11
    .line 12
    :cond_0
    sget-object v1, Lׅ/rj0;->ON_DESTROY:Lׅ/rj0;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lׅ/bk0;->х(Lׅ/rj0;)V

    .line 15
    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    iput-object v0, p0, Lׅ/kn;->B:Lׅ/bk0;

    .line 19
    .line 20
    invoke-super {p0}, Landroid/app/Dialog;->onStop()V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public setContentView(I)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lׅ/kn;->B()V

    .line 2
    invoke-super {p0, p1}, Landroid/app/Dialog;->setContentView(I)V

    return-void
.end method

.method public setContentView(Landroid/view/View;)V
    .locals 1

    const-string v0, "view"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-virtual {p0}, Lׅ/kn;->B()V

    .line 4
    invoke-super {p0, p1}, Landroid/app/Dialog;->setContentView(Landroid/view/View;)V

    return-void
.end method

.method public setContentView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V
    .locals 1

    const-string v0, "view"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    invoke-virtual {p0}, Lׅ/kn;->B()V

    .line 6
    invoke-super {p0, p1, p2}, Landroid/app/Dialog;->setContentView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    return-void
.end method
