.class public Ll5/S$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp4/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ll5/S;->updateDatas()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lp4/c<",
        "Lt4/c2;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ll5/S;


# direct methods
.method public constructor <init>(Ll5/S;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ll5/S$a;->a:Ll5/S;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic b(Ll5/S$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ll5/S$a;->e()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(Ll5/S$a;Lt4/c2;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Ll5/S$a;->d(Lt4/c2;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic d(Lt4/c2;)V
    .locals 2

    .line 1
    iget-object v0, p0, Ll5/S$a;->a:Ll5/S;

    .line 2
    .line 3
    iget v1, v0, Ll5/S;->c:I

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    invoke-static {v0}, Ll5/S;->C(Ll5/S;)Ll5/r0$a;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0}, Ll5/r0$a;->clearData()V

    .line 12
    .line 13
    .line 14
    :cond_0
    iget-object v0, p0, Ll5/S$a;->a:Ll5/S;

    .line 15
    .line 16
    invoke-static {v0}, Ll5/S;->C(Ll5/S;)Ll5/r0$a;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {p1}, Lt4/c2;->b()Ljava/util/List;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-interface {v0, p1}, Ll5/r0$a;->f(Ljava/util/List;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method private synthetic e()V
    .locals 2

    .line 1
    iget-object v0, p0, Ll5/S$a;->a:Ll5/S;

    .line 2
    .line 3
    invoke-static {v0}, Ll5/S;->C(Ll5/S;)Ll5/r0$a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-interface {v0, v1}, Ll5/r0$a;->a(Z)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public bridge synthetic a(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lt4/c2;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Ll5/S$a;->f(Lt4/c2;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public f(Lt4/c2;)V
    .locals 3

    .line 1
    iget-object v0, p0, Ll5/S$a;->a:Ll5/S;

    .line 2
    .line 3
    invoke-static {v0}, Ll5/S;->C(Ll5/S;)Ll5/r0$a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-interface {v0, v1}, Ll5/r0$a;->a(Z)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Lt4/c2;->b()Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    check-cast v1, Lt4/f;

    .line 30
    .line 31
    invoke-static {}, Lp4/b;->l()Lp4/b;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    invoke-virtual {v2, v1}, Lp4/b;->r(Lt4/f;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    iput-object v2, v1, Lt4/f;->qc:Ljava/lang/String;

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    iget-object v0, p0, Ll5/S$a;->a:Ll5/S;

    .line 43
    .line 44
    invoke-static {v0}, Ll5/S;->B(Ll5/S;)Landroid/app/Activity;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    new-instance v1, Ll5/P;

    .line 49
    .line 50
    invoke-direct {v1, p0, p1}, Ll5/P;-><init>(Ll5/S$a;Lt4/c2;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method public onFailed(Ljava/lang/Throwable;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    invoke-virtual {p1}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-static {p2, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    iget-object p1, p0, Ll5/S$a;->a:Ll5/S;

    .line 20
    .line 21
    invoke-static {p1}, Ll5/S;->C(Ll5/S;)Ll5/r0$a;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    const/4 p2, 0x0

    .line 26
    invoke-interface {p1, p2}, Ll5/r0$a;->a(Z)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public onStart()V
    .locals 2

    .line 1
    iget-object v0, p0, Ll5/S$a;->a:Ll5/S;

    .line 2
    .line 3
    invoke-static {v0}, Ll5/S;->B(Ll5/S;)Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Ll5/Q;

    .line 8
    .line 9
    invoke-direct {v1, p0}, Ll5/Q;-><init>(Ll5/S$a;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
