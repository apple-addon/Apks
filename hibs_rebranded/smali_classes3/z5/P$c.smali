.class public Lz5/P$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lu4/b$G;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lz5/P;->M(Ly4/d;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lu4/b$G<",
        "Ly4/r;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ly4/d;

.field public final synthetic b:Z

.field public final synthetic c:Lz5/P;


# direct methods
.method public constructor <init>(Lz5/P;Ly4/d;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lz5/P$c;->c:Lz5/P;

    .line 2
    .line 3
    iput-object p2, p0, Lz5/P$c;->a:Ly4/d;

    .line 4
    .line 5
    iput-boolean p3, p0, Lz5/P$c;->b:Z

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public static synthetic a(Lz5/P$c;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lz5/P$c;->b()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final synthetic b()V
    .locals 1

    .line 1
    iget-object v0, p0, Lz5/P$c;->c:Lz5/P;

    .line 2
    .line 3
    invoke-virtual {v0}, Lz5/P;->updateUI()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public c(Ly4/r;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lz5/P$c;->a:Ly4/d;

    .line 2
    .line 3
    invoke-virtual {p1}, Ly4/d;->w2()Ly4/w$a$d;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, Lz5/P$c;->a:Ly4/d;

    .line 10
    .line 11
    invoke-virtual {p1}, Ly4/d;->w2()Ly4/w$a$d;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iget-boolean v0, p0, Lz5/P$c;->b:Z

    .line 16
    .line 17
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {p1, v0}, Ly4/w$a$d;->f(Ljava/lang/Boolean;)V

    .line 22
    .line 23
    .line 24
    new-instance p1, Lz5/Q;

    .line 25
    .line 26
    invoke-direct {p1, p0}, Lz5/Q;-><init>(Lz5/P$c;)V

    .line 27
    .line 28
    .line 29
    invoke-static {p1}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 30
    .line 31
    .line 32
    iget-object p1, p0, Lz5/P$c;->c:Lz5/P;

    .line 33
    .line 34
    invoke-static {p1}, Lz5/P;->F(Lz5/P;)Landroid/app/Activity;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-static {}, Lcom/auraudio/music/tools/ResourcesUtil;->getInstance()Lcom/auraudio/music/tools/ResourcesUtil;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/ResourcesUtil;->getResources(Landroid/content/Context;)Landroid/content/res/Resources;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    const v1, 0x7f1304ac

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_0
    iget-object p1, p0, Lz5/P$c;->c:Lz5/P;

    .line 62
    .line 63
    invoke-static {p1}, Lz5/P;->F(Lz5/P;)Landroid/app/Activity;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    const-string v0, "operation failed"

    .line 68
    .line 69
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    :goto_0
    return-void
.end method

.method public onFailure(Ljava/lang/Exception;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lz5/P$c;->c:Lz5/P;

    .line 2
    .line 3
    invoke-static {v0}, Lz5/P;->F(Lz5/P;)Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-static {v0, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public bridge synthetic onResponse(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ly4/r;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lz5/P$c;->c(Ly4/r;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
