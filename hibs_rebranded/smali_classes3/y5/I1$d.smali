.class public Ly5/I1$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lu4/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ly5/I1;->M2(Landroid/content/Context;)V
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
.field public final synthetic a:Ly5/I1;


# direct methods
.method public constructor <init>(Ly5/I1;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly5/I1$d;->a:Ly5/I1;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic b(Ly5/I1$d;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Ly5/I1$d;->c()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public bridge synthetic a(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ly4/r;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Ly5/I1$d;->d(Ly4/r;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic c()V
    .locals 1

    .line 1
    iget-object v0, p0, Ly5/I1$d;->a:Ly5/I1;

    .line 2
    .line 3
    invoke-static {v0}, Ly5/I1;->a2(Ly5/I1;)Lz5/g1;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Ly5/I1$d;->a:Ly5/I1;

    .line 10
    .line 11
    invoke-static {v0}, Ly5/I1;->a2(Ly5/I1;)Lz5/g1;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-interface {v0}, Lz5/g1;->updateDatas()V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public d(Ly4/r;)V
    .locals 1

    .line 1
    new-instance p1, Ly5/L1;

    .line 2
    .line 3
    invoke-direct {p1, p0}, Ly5/L1;-><init>(Ly5/I1$d;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, Ly5/I1$d;->a:Ly5/I1;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-virtual {p1, v0}, Ly5/I1;->a(Z)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public onFailed(Ljava/lang/Throwable;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Ly5/I1$d;->a:Ly5/I1;

    .line 9
    .line 10
    const/4 p2, 0x0

    .line 11
    invoke-virtual {p1, p2}, Ly5/I1;->a(Z)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onStart()V
    .locals 2

    .line 1
    iget-object v0, p0, Ly5/I1$d;->a:Ly5/I1;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Ly5/I1;->a(Z)V

    .line 5
    .line 6
    .line 7
    return-void
.end method
