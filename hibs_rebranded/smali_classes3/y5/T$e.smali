.class public Ly5/T$e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lu4/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ly5/T;->X1(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lu4/a<",
        "Ly4/r;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ly5/T;


# direct methods
.method public constructor <init>(Ly5/T;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly5/T$e;->a:Ly5/T;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic b(Ly5/T$e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ly5/T$e;->g()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(Ly5/T$e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ly5/T$e;->h()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic d(Ly5/T$e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ly5/T$e;->f()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic e(Ly5/T$e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ly5/T$e;->i()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic f()V
    .locals 1

    .line 1
    iget-object v0, p0, Ly5/T$e;->a:Ly5/T;

    .line 2
    .line 3
    invoke-static {v0}, Ly5/T;->F1(Ly5/T;)Lz5/b1;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Ly5/T$e;->a:Ly5/T;

    .line 10
    .line 11
    invoke-static {v0}, Ly5/T;->F1(Ly5/T;)Lz5/b1;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-interface {v0}, Lt5/p;->updateDatas()V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method private synthetic g()V
    .locals 1

    .line 1
    iget-object v0, p0, Ly5/T$e;->a:Ly5/T;

    .line 2
    .line 3
    invoke-static {v0}, Ly5/T;->M1(Ly5/T;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private synthetic h()V
    .locals 1

    .line 1
    iget-object v0, p0, Ly5/T$e;->a:Ly5/T;

    .line 2
    .line 3
    invoke-static {v0}, Ly5/T;->H1(Ly5/T;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private synthetic i()V
    .locals 3

    .line 1
    iget-object v0, p0, Ly5/T$e;->a:Ly5/T;

    .line 2
    .line 3
    const-string v1, ""

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    invoke-static {v0, v1, v2}, Ly5/T;->N1(Ly5/T;Ljava/lang/String;Z)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public bridge synthetic a(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ly4/r;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Ly5/T$e;->j(Ly4/r;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public j(Ly4/r;)V
    .locals 0

    .line 1
    new-instance p1, Ly5/W;

    .line 2
    .line 3
    invoke-direct {p1, p0}, Ly5/W;-><init>(Ly5/T$e;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    new-instance p1, Ly5/X;

    .line 10
    .line 11
    invoke-direct {p1, p0}, Ly5/X;-><init>(Ly5/T$e;)V

    .line 12
    .line 13
    .line 14
    invoke-static {p1}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public onFailed(Ljava/lang/Throwable;Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p1, p0, Ly5/T$e;->a:Ly5/T;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    new-instance p1, Ly5/V;

    .line 11
    .line 12
    invoke-direct {p1, p0}, Ly5/V;-><init>(Ly5/T$e;)V

    .line 13
    .line 14
    .line 15
    invoke-static {p1}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public onStart()V
    .locals 1

    .line 1
    new-instance v0, Ly5/U;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Ly5/U;-><init>(Ly5/T$e;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method
