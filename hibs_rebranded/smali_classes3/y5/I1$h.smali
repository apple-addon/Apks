.class public Ly5/I1$h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lu4/b$G;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ly5/I1;->K2(Landroid/app/Activity;Ly4/d;Ljava/lang/Runnable;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lu4/b$G<",
        "Ly4/w;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Landroid/app/Activity;

.field public final synthetic b:Ly5/I1;


# direct methods
.method public constructor <init>(Ly5/I1;Landroid/app/Activity;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Ly5/I1$h;->b:Ly5/I1;

    .line 2
    .line 3
    iput-object p2, p0, Ly5/I1$h;->a:Landroid/app/Activity;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public static synthetic a(Ly5/I1$h;Landroid/app/Activity;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Ly5/I1$h;->d(Landroid/app/Activity;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(Ly5/I1$h;Ljava/lang/Exception;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Ly5/I1$h;->c(Ljava/lang/Exception;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic c(Ljava/lang/Exception;)V
    .locals 1

    .line 1
    iget-object v0, p0, Ly5/I1$h;->b:Ly5/I1;

    .line 2
    .line 3
    invoke-static {v0}, Ly5/I1;->h2(Ly5/I1;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-static {v0, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method private synthetic d(Landroid/app/Activity;)V
    .locals 2

    .line 1
    iget-object v0, p0, Ly5/I1$h;->b:Ly5/I1;

    .line 2
    .line 3
    invoke-static {v0}, Ly5/I1;->g2(Ly5/I1;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const v1, 0x7f1301ec

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-static {v0, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public e(Ly4/w;)V
    .locals 2

    .line 1
    iget-object p1, p0, Ly5/I1$h;->b:Ly5/I1;

    .line 2
    .line 3
    invoke-static {p1}, Ly5/I1;->f2(Ly5/I1;)Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object v0, p0, Ly5/I1$h;->a:Landroid/app/Activity;

    .line 8
    .line 9
    new-instance v1, Ly5/P1;

    .line 10
    .line 11
    invoke-direct {v1, p0, v0}, Ly5/P1;-><init>(Ly5/I1$h;Landroid/app/Activity;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public onFailure(Ljava/lang/Exception;)V
    .locals 2

    .line 1
    iget-object v0, p0, Ly5/I1$h;->b:Ly5/I1;

    .line 2
    .line 3
    invoke-static {v0}, Ly5/I1;->e2(Ly5/I1;)Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Ly5/O1;

    .line 8
    .line 9
    invoke-direct {v1, p0, p1}, Ly5/O1;-><init>(Ly5/I1$h;Ljava/lang/Exception;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public bridge synthetic onResponse(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ly4/w;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Ly5/I1$h;->e(Ly4/w;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
