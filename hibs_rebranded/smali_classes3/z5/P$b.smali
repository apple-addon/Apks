.class public Lz5/P$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lu4/b$E;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lz5/P;->M(Ly4/d;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Ly4/d;

.field public final synthetic b:Lz5/P;


# direct methods
.method public constructor <init>(Lz5/P;Ly4/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lz5/P$b;->b:Lz5/P;

    .line 2
    .line 3
    iput-object p2, p0, Lz5/P$b;->a:Ly4/d;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(Ly4/c;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Ly4/c;->e()Ly4/u;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, Ly4/c;->e()Ly4/u;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p1}, Ly4/u;->f()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    iget-object p1, p0, Lz5/P$b;->b:Lz5/P;

    .line 20
    .line 21
    iget-object v0, p0, Lz5/P$b;->a:Ly4/d;

    .line 22
    .line 23
    invoke-static {p1, v0}, Lz5/P;->I(Lz5/P;Ly4/d;)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    iget-object p1, p0, Lz5/P$b;->b:Lz5/P;

    .line 28
    .line 29
    invoke-static {p1}, Lz5/P;->F(Lz5/P;)Landroid/app/Activity;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    const-string v0, "login failed"

    .line 34
    .line 35
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    :goto_0
    return-void
.end method

.method public onFailure(Ljava/lang/Exception;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lz5/P$b;->b:Lz5/P;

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
