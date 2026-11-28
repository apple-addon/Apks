.class public final Lׅ/o70;
.super Lׅ/qq0;
.source "_"

# interfaces
.implements Lׅ/h82;
.implements Lׅ/qk0;
.implements Lׅ/sm1;
.implements Lׅ/g80;


# instance fields
.field public final e:Lׅ/p70;

.field public final f:Lׅ/p70;

.field public final g:Landroid/os/Handler;

.field public final h:Lׅ/d80;

.field public final synthetic i:Lׅ/p70;


# direct methods
.method public constructor <init>(Lׅ/p70;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/o70;->i:Lׅ/p70;

    .line 5
    .line 6
    new-instance v0, Landroid/os/Handler;

    .line 7
    .line 8
    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lׅ/o70;->e:Lׅ/p70;

    .line 12
    .line 13
    iput-object p1, p0, Lׅ/o70;->f:Lׅ/p70;

    .line 14
    .line 15
    iput-object v0, p0, Lׅ/o70;->g:Landroid/os/Handler;

    .line 16
    .line 17
    new-instance p1, Lׅ/d80;

    .line 18
    .line 19
    invoke-direct {p1}, Landroidx/fragment/app/A;-><init>()V

    .line 20
    .line 21
    .line 22
    iput-object p1, p0, Lׅ/o70;->h:Lׅ/d80;

    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public final I(I)Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/o70;->i:Lׅ/p70;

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

.method public final J()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/o70;->i:Lׅ/p70;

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

.method public final getLifecycle()Lׅ/kk0;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/o70;->i:Lׅ/p70;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/p70;->e:Lׅ/sk0;

    .line 4
    .line 5
    return-object v0
.end method

.method public final getSavedStateRegistry()Lׅ/pm1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/o70;->i:Lׅ/p70;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/ao;->getSavedStateRegistry()Lׅ/pm1;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final getViewModelStore()Lׅ/g82;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/o70;->i:Lׅ/p70;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/ao;->getViewModelStore()Lׅ/g82;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final В(Landroidx/fragment/app/B;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/o70;->i:Lׅ/p70;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/p70;->onAttachFragment(Landroidx/fragment/app/B;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
